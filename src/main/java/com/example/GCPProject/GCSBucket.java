package com.example.GCPProject;

import com.google.cloud.storage.Bucket;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import org.springframework.stereotype.Service;

@Service
public class GCSBucket {

    private final Storage storage;

    public GCSBucket(){
        this.storage = StorageOptions.getDefaultInstance().getService();
    }

    public void listAllBuckets(){
        System.out.println("Listing all buckets");
        for (Bucket bucket : storage.list().iterateAll()){
            System.out.println(bucket.getName());
        }
    }
}
