package com.dit.Service.impl;


import com.dit.Dto.Request;
import com.dit.Dto.ResponseCounterInfo;
import com.dit.Dto.ResponseDto;
import com.dit.Service.PrintTextConsoleInterface;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.annotation.PostConstruct;

import java.util.*;

@Service
public class PrintTextConsoleService implements PrintTextConsoleInterface {

    private final Map<String, Map<String, Request>> requestsMap = new HashMap<>();
    private final LinkedList<Object[]> requestsQueue = new LinkedList<>();

    @Value("${print.thread.count:2}")
    private Integer threadCount;

    @PostConstruct
    public void init() {
        for (int i = 0; i < threadCount; i++) {
            new Thread(() -> {
                try {
                    while (true) {
                        Object[] task;

                        synchronized (requestsQueue) {
                            while (requestsQueue.isEmpty()) {
                                requestsQueue.wait();
                            }
                            task = requestsQueue.removeFirst();
                        }

                        if (task == null) break;

                        Request req = (Request) task[0];
                        int reqDelay = (int) task[1];
                        Object requestLock = task[2];

                        System.out.println(Thread.currentThread().getName()
                                + ": " + req.getUsername()
                                + " " + req.getText()
                                + " " + req.getDelay()
                                + " " + req.getTimeout());

                        reqDelay--;

                        if (reqDelay > 0) {
                            try {
                                Thread.sleep(req. getTimeout());
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                            }

                            task[1] = reqDelay;

                            synchronized (requestsQueue) {
                                requestsQueue.addLast(task);
                                requestsQueue.notifyAll();
                            }
                        } else {
                            synchronized (requestsMap) {
                                if (! requestsMap.containsKey(req.getUsername())) {
                                    requestsMap.put(req.getUsername(), new HashMap<>());
                                }
                                requestsMap.get(req.getUsername()).put(req.getText(), req);
                            }

                            synchronized (requestLock) {
                                requestLock.notifyAll();
                            }
                        }
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }).start();
        }
    }

    public void printTextConsole(Request request) throws InterruptedException {
        if (request == null || request.getDelay() <= 0) return;

        Object requestLock = new Object();
        Object[] task = new Object[]{request, request.getDelay(), requestLock};

        synchronized (requestsQueue) {
            requestsQueue.addLast(task);
            requestsQueue.notifyAll();
        }

        synchronized (requestLock) {
            requestLock.wait();
        }
    }

    @Override
    public List<ResponseDto> printTextsByUser() {
        List<ResponseDto> responseDtos = new ArrayList<>();

        synchronized (requestsMap) {
            requestsMap.forEach((s, requestMapByText) -> {
                ResponseDto responseDto = new ResponseDto();
                responseDto.setUsername(s);
                Map<String, ResponseCounterInfo> mapByText = new HashMap<>();

                requestMapByText.forEach((text, request) -> {
                    ResponseCounterInfo responseCounterInfo = new ResponseCounterInfo(request.getDelay(), request.getTimeout());
                    mapByText.put(text, responseCounterInfo);
                });
                responseDto.setRequestMap(mapByText);
                responseDtos.add(responseDto);
            });
        }

        return responseDtos;
    }
}

