package com.solactive.learning.flo.k8slist;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(K8sListConfigProperties.class)
public class K8slistApplication {

   public static void main(String[] args) {
      SpringApplication.run(K8slistApplication.class, args);
   }

}
