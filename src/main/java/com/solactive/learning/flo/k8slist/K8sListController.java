package com.solactive.learning.flo.k8slist;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class K8sListController {

	private final K8sListConfigProperties configProperties;

	public K8sListController(K8sListConfigProperties configProperties) {
		this.configProperties = configProperties;
	}

	@GetMapping("/key")
	String value() {
		return configProperties.getKey();
	}

}
