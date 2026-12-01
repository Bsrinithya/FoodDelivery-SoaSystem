package soa.controller;

import java.util.Map;

import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import soa.service.GatewayService;

@RestController
@RequestMapping("gateway")
public class GatewayController {

	GatewayService GS;
	
	public GatewayController(GatewayService GS)
	{
		this.GS = GS;
	}
	
	@GetMapping("{service}/{endpoint}")
	public Object getService(@PathVariable String service, 
							 @PathVariable String endpoint)
	{
		return GS.invokeService(HttpMethod.GET, service, endpoint, null);
	}
	
	@PostMapping("{service}/{endpoint}")
	public Object postService(@PathVariable String service,
							  @PathVariable String endpoint,
							  @RequestBody Map<String, Object> data)
	{
		return GS.invokeService(HttpMethod.POST, service, endpoint, data);
	}
}
