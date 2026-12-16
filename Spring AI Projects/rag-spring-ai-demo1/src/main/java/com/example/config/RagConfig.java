package com.example.config;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
@Configuration
public class RagConfig {
 @Value("classpath:/hrpolicy.txt")
    private Resource hrpolicy;


    @Bean
    SimpleVectorStore simpleVectorStore(EmbeddingModel embeddingModel) {
        SimpleVectorStore vectorStore
                    =  SimpleVectorStore.builder(embeddingModel).build();
        File vectorStoreFile =
                new File("d:/aivectorfile/vector_store_hrpolicy.json"); 

        if(vectorStoreFile.exists()) {
            System.out.println("Loaded Vector Store File!");
            vectorStore.load(vectorStoreFile);
        } else {

            System.out.println("Create Vector File");
            TextReader textReader = new TextReader(hrpolicy);
            textReader.getCustomMetadata()
                    .put("filename", "products.txt");
            List<Document> documents = textReader.get();

        // TextSplitter textSplitter = new TokenTextSplitter();
           TextSplitter textSplitter = new TokenTextSplitter(
                    50,      // chunk size (tokens)
                    20,      // minimum chunk size in characters
                    5,       // minimum chunk length to embed
                    1000,    // maximum number of chunks
                    true,    // keep separators
                    List.of('.', '?', '!', ';', ':', '\n')
            );
            
            //split into many chunks..
            List<Document> splitDocuments = textSplitter.apply(documents);
            //added in the vector store
         vectorStore.add(splitDocuments);
            //saved as JSON file
            vectorStore.save(vectorStoreFile);
        }
        return vectorStore;
    }
/*
@Bean
SimpleVectorStore simpleVectorStore(EmbeddingModel embeddingModel) {

    SimpleVectorStore vectorStore =
            SimpleVectorStore.builder(embeddingModel).build();

    File vectorStoreFile =
            new File("d:/aivectorfile/vector_store_products.json");

    if (vectorStoreFile.exists()) {

        System.out.println("Loaded Vector Store File!");
        vectorStore.load(vectorStoreFile);

    } else {

        System.out.println("Create Vector File");

        TextReader textReader = new TextReader(products);

        String content = textReader.get()
                .get(0)
                .getText();

        // Split based on PRODUCT ID
        String[] productChunks = content.split("(?=PRODUCT ID:)");

        List<Document> documents = new ArrayList<>();

        for (String chunk : productChunks) {

            if (chunk.contains("PRODUCT ID:")) {
                documents.add(new Document(chunk.trim()));
            }
        }

        System.out.println("Total Product Documents: "
                + documents.size());

        // Add documents to vector store
        vectorStore.add(documents);

        // Save vector store
        vectorStore.save(vectorStoreFile);
    }

    return vectorStore;
}*/

}
