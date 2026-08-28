package org.example.demo.controller;

import lombok.RequiredArgsConstructor;
import org.example.demo.service.RAGService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/document")
public class DocumentController {
    private final RAGService ragService;
    @PostMapping
    public String addDocument(@RequestParam("document") MultipartFile document){
        return ragService.loadAndReadFile(document);
    }
}
