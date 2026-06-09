package org.example.testrestsoapcodegeneration.controller;

import org.example.client.api.CounterApi;
import org.example.client.api.FileApi;
import org.example.client.model.FileResponseDto;
import org.example.client.model.TestResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {

    private final FileApi fileApi;
    private final CounterApi counterApi;

    public TestController(FileApi fileApi, CounterApi counterApi) {
        this.fileApi = fileApi;
        this.counterApi = counterApi;
    }

    @GetMapping("/test")
    public ResponseEntity<?> testRequest() {
        FileResponseDto listFiles = fileApi.getListFiles();

        return new ResponseEntity<>(listFiles, HttpStatus.OK);
    }

    @GetMapping("/test/counter")
    public ResponseEntity<?> testCounterRequest() {
        TestResponseDto counter = counterApi.getCounter(1L);

        return new ResponseEntity<>(counter, HttpStatus.OK);
    }

}
