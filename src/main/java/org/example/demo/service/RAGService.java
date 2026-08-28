package org.example.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RAGService {
    private final VectorStore vectorStore;
    public String loadAndReadFile(MultipartFile file) {
        try {
            Resource resource = file.getResource();
            TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(resource);
            List<Document>documents=tikaDocumentReader.get();
            TokenTextSplitter tokenTextSplitter= TokenTextSplitter.builder().build();
            List<Document>chunk=tokenTextSplitter.split(documents);
            vectorStore.add(chunk);
            return "read successfully";
        }catch (Exception e){
            return "read failed";
        }
    }
}
