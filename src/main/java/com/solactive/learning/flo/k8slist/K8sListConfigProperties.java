package com.solactive.learning.flo.k8slist;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("config.map")
public class K8sListConfigProperties {

	private String key;

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}
}
