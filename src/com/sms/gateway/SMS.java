package com.sms.gateway;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;

import javax.net.ssl.HttpsURLConnection;

public class SMS {
	
	public static void sendSms(String mobileNumber,String otp)
	{
		try
		{
		
		String apiKey="pl3LdwW9R5mbaeBD6zcJn8UvfTVNiZrFOxMXCquK4jY7kI2oA09Qi60TfNPEx5glAwz4UVLKYX1CIStO";
		String sendId="FSTSMS";
		//important step...
		otp=URLEncoder.encode(otp, "UTF-8");
		String language="english";
		
		String route="otp";
		
		String myUrl="https://www.fast2sms.com/dev/voice?authorization="+apiKey+"&variables_values="+otp+"&route=otp&numbers="+mobileNumber;
		
	//	String myUrl="https://www.fast2sms.com/dev/voice?authorization="+apiKey+"&sender_id="+sendId+"&message="+message+"&language="+language+"&route="+route+"&numbers="+mobileNumber;
		
		//sending get request using java...
		
		URL url=new URL(myUrl);
		
		HttpsURLConnection con=(HttpsURLConnection)url.openConnection();
		
		
		con.setRequestMethod("GET");
		
		con.setRequestProperty("User-Agent", "Mozilla/5.0");
		con.setRequestProperty("cache-control", "no-cache");
		System.out.println("Wait..............");
		
		int code=con.getResponseCode();
		
		System.out.println("Response code : "+code);
		
		StringBuffer response=new StringBuffer();
		
		BufferedReader br=new BufferedReader(new InputStreamReader(con.getInputStream()));
		
		while(true)
		{
			String line=br.readLine();
			if(line==null)
			{
				break;
			}
			response.append(line);
		}
		System.out.println("1");
		System.out.println(response);
		System.out.println("2");
		
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	/*
	
	public static void main(String[] args) {
		
		
		sendSms("HetTanyya", "7218664950");
		
	}
	*/
}