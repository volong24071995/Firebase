package com.example.firebase;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.WriteResult;
import com.google.firebase.cloud.FirestoreClient;
import io.micrometer.common.util.StringUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class FirestoreService {

    //Khỏi tạo connect
    private final Firestore db = FirestoreClient.getFirestore();

    //Collection vào database nào
    //private final Firestore db = FirestoreClient.getFirestore().collection("users");

    public String saveUser(String userId, String name) throws Exception {
        Map<String, Object> user = new HashMap<>();
        user.put("name", name);

        //Collection vào database users
        //Record userId
        //Set value user vào record đó
        ApiFuture<WriteResult> result = db.collection("users").document(userId).set(user);
        return result.get().getUpdateTime().toString();
    }

    public Map<String, Object> getUser(String userId) throws Exception {
        //Collection vào database users
        //Record userId
        //Get thông tin từ record đó về
        DocumentSnapshot document = db.collection("users").document(userId).get().get();
        if (document.exists()) {
            return document.getData();
        }
        return null;
    }
}
