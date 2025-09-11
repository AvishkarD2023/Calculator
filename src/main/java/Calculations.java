

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
/**
 * Servlet implementation class Calculations
 */
@WebServlet("/Calculations")
public class Calculations extends HttpServlet {
	private static final long serialVersionUID = 1L;
	   
  
    public Calculations() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		
		int a = Integer.parseInt(request.getParameter("num1"));
		int b = Integer.parseInt(request.getParameter("num2"));
		String btn = request.getParameter("bt1");
		
		int ans=0;
		if(btn.equals("1")) ans = a+b;
		else if(btn.equals("2")) ans = a-b;
		else if(btn.equals("3")) ans = a*b;
		else if(btn.equals("4")) ans = a/b;
		
//		int randomIdx = (int)(Math.random() * jokes.length);
//		String randomJokes = jokes[randomIdx];
		
		
		String randomJokes = getRandomJokes();
		
		
		response.sendRedirect("NewFile.jsp?ans="+ans+"&Jokes="+randomJokes);
	}
	private String getRandomJokes() {
		String apiUrl = "https://official-joke-api.appspot.com/jokes/random";
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder responseContent = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                responseContent.append(line);
            }
            reader.close();

            // 🔹 Parse JSON using Gson
            Gson gson = new Gson();
            JsonObject jsonObject = gson.fromJson(responseContent.toString(), JsonObject.class);

            String setup = jsonObject.get("setup").getAsString();
            String punchline = jsonObject.get("punchline").getAsString();

            return setup + " " + punchline;

        } catch (Exception e) {
            e.printStackTrace();
            return "Couldn't fetch a joke at the moment.";
        }
	}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
