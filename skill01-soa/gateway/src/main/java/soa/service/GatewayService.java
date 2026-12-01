package soa.service;

import java.util.List;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GatewayService {

	DiscoveryClient DC;
	
	public GatewayService(DiscoveryClient DC)
	{
		this.DC = DC;
	}
	
	public Object invokeService(HttpMethod method, String service, String endpoint, Object data)
	{
		List<ServiceInstance> services = DC.getInstances(service);
		if(services.isEmpty())
			throw new RuntimeException("No services found");
		ServiceInstance instance = services.get(0);
		//String url = instance.getUri() + "/api/" + endpoint;
		String url = String.format("%s/api/%s", instance.getUri(), endpoint);
		
		RestClient client = RestClient.create();
		if(method == HttpMethod.POST)
			return client.post().uri(url).body(data).retrieve().body(String.class);
		
		return client.get().uri(url).retrieve().body(String.class); 
	}
}
