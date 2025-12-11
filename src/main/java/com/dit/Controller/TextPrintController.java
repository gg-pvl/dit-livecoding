package com.dit.Controller;


import com.dit.Dto.Request;
import com.dit.Dto.ResponseDto;
import com.dit.Service.PrintTextConsoleInterface;
import com.dit.Service.impl.PrintTextConsoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
public class TextPrintController {

    private final PrintTextConsoleInterface printTextConsoleService;


    @Autowired
    public TextPrintController(PrintTextConsoleService printTextConsoleService) {
        this.printTextConsoleService = printTextConsoleService;
    }

    @PostMapping(value = "/printText", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity printTextConsole(@RequestBody Request request) throws InterruptedException, ExecutionException {
        printTextConsoleService.printTextConsole(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/printUsersInfo")
    public ResponseEntity<List<ResponseDto>> printUsersInfo() throws InterruptedException {
        return ResponseEntity.ok(printTextConsoleService.printTextsByUser());
    }
}
