

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class Calculations
 */
@WebServlet("/Calculations")
public class Calculations extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private String[] jokes = {
			"The past, present, and future walk into a bar. It was tense.",
			"Why don't scientists trust atoms? Because they make up everything.",
			"My wife asked me to stop singing Oasis songs in the house. I said maybe.",
			"I'm reading a book on anti-gravity. It's impossible to put down.",
			"A bear walks into a bar and says, Give me a whiskey and... cola.",
			"The bartender asks, Why the long pause? The bear replies, I'm a bear.",
			"I've got a great joke about construction, but I'm still working on it.",
			"My boss told me to have a good day, so I went home.",
			"I went to a seafood disco last night... and pulled a mussel.",
			"Did you hear about the two guys who stole a calendar? They each got six months",
	};
       
  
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
		
		int randomIdx = (int)(Math.random() * jokes.length);
		String randomJokes = jokes[randomIdx];
		
		response.sendRedirect("NewFile.jsp?ans="+ans+"&Jokes="+randomJokes);
	}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
