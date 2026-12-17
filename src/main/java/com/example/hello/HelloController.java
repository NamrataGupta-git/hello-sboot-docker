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

// manually created a GKE cluster for deployment

ERROR: (gcloud.container.clusters.get-credentials) ResponseError: code=403, message=Required 
"container.clusters.get" permission(s) for "projects/project-4f4648a6-bab6-47a6-83b
/locations/us-central1/clusters/my-gke-cluster". This command is authenticated as 
507485193043-compute@developer.gserviceaccount.com which is the active account specified 
by the [core/account] property. Add role="roles/container.clusterViewer"
*/

/*
 "Deploy": CRITICAL: ACTION REQUIRED: gke-gcloud-auth-plugin, which is needed for continued use 
 of kubectl, was not found or is not executable. Install gke-gcloud-auth-plugin for use 
 with kubectl by following 
 https://cloud.google.com/kubernetes-engine/docs/how-to/cluster-access-for-kubectl#install_plugin
*/
/*
Use the Google Cloud CLI :latest image for your Cloud Build Deploy step:
*/


