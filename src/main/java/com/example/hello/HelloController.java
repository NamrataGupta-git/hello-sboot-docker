package com.example.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {

        return "Hello World from Spring Boot Docker!";
    }
}


/*
For Local :::
docker build -t hello-springboot-docker:1.0 .	
docker run -p 8080:8080 hello-springboot-docker:1.0
http://localhost:8080/hello
*/


/////////////////////
/// 
/*  for service-507485193043@gcp-sa-cloudbuild.iam.gserviceaccount.com:
roles/developerconnect.tokenAccessor on project-4f4648a6-bab6-47a6-83b

507485193043-compute@developer.gserviceaccount.com:
roles/developerconnect.readTokenAccessor on project-4f4648a6-bab6-47a6-83b */

/*
Navigate to IAM & Admin → IAM.
Identify the service account used by Cloud Build.
Grant it the Artifact Registry Writer role (roles/artifactregistry.writer), preferably on the specific repository.
Ensure it can write build logs to Cloud Logging.
*/





