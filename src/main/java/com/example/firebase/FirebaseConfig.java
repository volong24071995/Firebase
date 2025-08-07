package com.example.firebase;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

@Configuration
public class FirebaseConfig {
    private final Logger log = LoggerFactory.getLogger(FirebaseConfig.class);

//Cách 1: init bằng base64
@Value("${app.firebase-configuration-file.content}")
private String firebaseConfigContent;
    @PostConstruct
    public void initializeBase64() {
        try {
            //Init firebase json file
            byte[] text = Base64.decodeBase64(firebaseConfigContent);
            InputStream targetStream = new ByteArrayInputStream(text);
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(
                            GoogleCredentials.fromStream(targetStream))
                    .build();

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
                log.info("Firebase application has been initialized");
            }
        } catch (IOException e) {
            log.error(e.getMessage());
        }
    }


//Cách 2: init bằng file ko mã hoá base64
//    @PostConstruct
//    public void initializeFileJson() {
//        try {
//            //trực tiếp vào resource để lấy file này
//            //thay thế file, cái này chỉ chạy ở local, ko đẩy lên git được vì vi phạm sercurity chỉ dung để học hiểu và test
//            InputStream serviceAccount = getClass().getClassLoader().getResourceAsStream("firebasejson.json");
//
//            if (serviceAccount == null) {
//                throw new IllegalStateException("Cannot find firebasejson.json in resources folder!");
//            }
//
//            FirebaseOptions options = FirebaseOptions.builder()
//                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
//                    .build();
//
//            if (FirebaseApp.getApps().isEmpty()) {
//                FirebaseApp.initializeApp(options);
//                log.info("✅ Firebase application has been initialized!");
//            }
//
//        } catch (IOException e) {
//            throw new RuntimeException("❌ Error initializing Firebase", e);
//        }
//    }
}
