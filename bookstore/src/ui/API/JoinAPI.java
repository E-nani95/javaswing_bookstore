package ui.API;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;
import db.MessageDTO;
import db.UserDTO;

public class JoinAPI {
	private final HttpClient client = HttpClient.newHttpClient();
	private final ObjectMapper objectMapper;
	
	String baseurl ="http://localhost:2025/api";
	
	public JoinAPI() {
		this.objectMapper = new ObjectMapper();
		this.objectMapper.configure(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES, true);
	}
	
	public CompletableFuture<MessageDTO> join(UserDTO userDTO){
		String url=baseurl+"/SignUp";
		
		try {
			String requestBody = objectMapper.writeValueAsString(userDTO);
			HttpRequest request =HttpRequest.newBuilder()
					.uri(URI.create(url))
					.header("Content-Type", "application/json; charset=UTF-8")
					.header("Accept", "application/json")
					.POST(HttpRequest.BodyPublishers.ofString(requestBody, StandardCharsets.UTF_8))
					.build();
			return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
					.thenApply(this::parseLogin);
		} catch (Exception e) {
			
			return CompletableFuture.failedFuture(new RuntimeException("JSON변환실패", e));
		}

	}
	
    private MessageDTO parseLogin(HttpResponse<String> response) {
        // --- 디버깅을 위한 코드 추가 ---
        System.out.println("========== 서버 실제 응답 ==========");
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: '" + response.body() + "'"); // 작은따옴표로 감싸서 공백 확인
        System.out.println("=================================");
        // ------------------------------------
        try {
            // HTTP 상태 코드가 2xx가 아니면 예외 발생
            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new RuntimeException("HTTP Error: " + response.statusCode() + " " + response.body());
            }
            return objectMapper.readValue(response.body(), MessageDTO.class);
        } catch (Exception e) {
            throw new RuntimeException("JSON 파싱 실패", e);
        }
    }
}
