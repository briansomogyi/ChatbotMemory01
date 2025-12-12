package org.example;

import io.qdrant.client.QdrantClient;
import io.qdrant.client.QdrantGrpcClient;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        QdrantClient client = new QdrantClient(
                QdrantGrpcClient.newBuilder(
                                "8b10e3c8-824e-4933-b160-9df6b3f83e99.europe-west3-0.gcp.cloud.qdrant.io",
                                6334,
                                true
                        )
                        .withApiKey("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJhY2Nlc3MiOiJtIn0.-zPp479dc0uYM1pycLWuKtmL0Ot236SzHrHYYhQB98k")
                        .build()
        );

        List<String> collections = client.listCollectionsAsync(Duration.ofSeconds(5)).get();

        assert collections != null;
        System.out.printf(collections.toString());
    }
}