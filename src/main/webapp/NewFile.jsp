<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Calculator</title>

<style type="text/css">
/* General body styling */
body {
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
  font-size: 28px;
  text-align: center;
  margin: 0;
  padding: 0;
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  background: linear-gradient(120deg, #84fab0 0%, #8fd3f4 100%);
  color: #fff;
}

/* Headings */
h1, h3 {
  margin: 10px 0;
  font-weight: 600;
  text-shadow: 2px 2px 8px rgba(0, 0, 0, 0.3);
}

/* Input fields */
input {
  font-size: 22px;
  padding: 12px 20px;
  margin: 10px;
  border-radius: 12px;
  border: none;
  outline: none;
  color: #333;
  background-color: #fff;
  transition: 0.3s ease;
}
input:focus {
  box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.4);
  transform: scale(1.05);
}

/* Buttons */
button {
  font-size: 22px;
  padding: 12px 24px;
  margin: 10px;
  border-radius: 12px;
  border: none;
  background: linear-gradient(135deg, #000, #333);
  color: #fff;
  cursor: pointer;
  transition: 0.3s ease;
}
button:hover {
  background: linear-gradient(135deg, #222, #555);
  transform: translateY(-3px) scale(1.05);
  box-shadow: 0 6px 15px rgba(0,0,0,0.3);
}

/* Images */
img {
  width: 200px;
  max-width: 25%;
  margin-top: 20px;
  border-radius: 15px;
  transition: transform 0.4s ease, box-shadow 0.3s ease;
}
img:hover {
  transform: scale(1.15);
  box-shadow: 0 12px 25px rgba(0,0,0,0.4);
}
</style>

</head>
<body>
<h1>Joke of the Day</h1>
<h3>😂<%= request.getParameter("Jokes") %></h3>
<img src="images/hii.gif">

<form action="Calculations" method="get">
	<input type="text" name="num1" placeholder="First Number"></input>
	<input type="text" name="num2" placeholder="Second Number"></input>
	
	
	<button name="bt1" value="1">+</button>
	<button name="bt1" value="2">-</button>
	<button name="bt1" value="3">*</button>	
	<button name="bt1" value="4">/</button>
</form>

<h1>Ans : <%= request.getParameter("ans") %></h1>
</body>
</html>