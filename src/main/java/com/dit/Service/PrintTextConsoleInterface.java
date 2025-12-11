package com.dit.Service;


import com.dit.Dto.Request;
import com.dit.Dto.ResponseDto;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface PrintTextConsoleInterface {

    void printTextConsole(Request request) throws InterruptedException, ExecutionException;

    List<ResponseDto> printTextsByUser();
}
