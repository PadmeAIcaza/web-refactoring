package facts;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


/**
 * Servlet implementation class FactServlet
 * handles the display of random facts, search functionality, and serach history
 */
@WebServlet("/FactServlet")

public class FactServlet extends HttpServlet {

	// constants for file paths and servlet URL
	private static final String jsFile = "/facts/facts.js";
	private static final String thisServlet = "http://localhost:8080/FactsProject/";
	
	// FactList instance to store the facts
	private FactList list;

	/**
     * initializes the servlet by loading facts from an XML file.
     */
	@Override
	public void init() throws ServletException{
		super.init();
		final String xmlFile = getServletContext().getRealPath("/WEB-INF/data/facts.xml");
		Parser parser = new Parser(xmlFile);
		list = parser.getFactList(); // populate fact list from the XML file
	}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 * handles POST requests by redirecting to doGet.
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
		
		// get the parameters from the form
	    String author = request.getParameter("author");
	    String type = request.getParameter("type");
	    String text = request.getParameter("text");

	    // validate input data
	    if (author == null || author.trim().isEmpty()) {
	        response.getWriter().println("Author is required.");
	        return;
	    }
	    if (type == null || type.trim().isEmpty()) {
	        response.getWriter().println("Type is required.");
	        return;
	    }
	    if (text == null || text.trim().isEmpty()) {
	        response.getWriter().println("Fact text is required.");
	        return;
	    }

	    // create and add the new fact
	    Fact newFact = new Fact();
	    newFact.setAuthor(author);
	    newFact.setType(type);
	    newFact.setText(text);

	    list.addFact(newFact); // add the fact to the FactList

	    // redirect or show success message
	    response.getWriter().println("Fact added successfully!");
	}


	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 * handles GET requests, processes search parameters, and generates the HTML response.
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    // get search parameters
	    String searchText  = request.getParameter("searchText");
	    String searchMode = request.getParameter("searchMode");

	    // get session and context objects
	    HttpSession session = request.getSession();
	    ServletContext servContext = getServletContext();
	    
	    // manage search history
	    updateSearchHistory(session, servContext, searchText);
	    
	    // prepare HTML response
	    response.setContentType("text/html");
	    PrintWriter out = response.getWriter();
	    
	    // print HTML sections
	    printHeader(out);
	    printBody(out);
	    printSearchResults(out, searchText, searchMode);
	    printSearchHistory(out, session, servContext);
	    printFooter(out);
	    
	 // html for new feature 
	    out.println("<h3>Add a New Fact</h3>");
	    out.println("<form method=\"post\" action=\"FactServlet\">");
	    out.println("    <label for=\"author\">Author:</label>");
	    out.println("    <input type=\"text\" id=\"author\" name=\"author\" required><br><br>");
	    out.println("    <label for=\"type\">Type:</label>");
	    out.println("    <input type=\"text\" id=\"type\" name=\"type\" required><br><br>");
	    out.println("    <label for=\"text\">Fact Text:</label>");
	    out.println("    <textarea id=\"text\" name=\"text\" required></textarea><br><br>");
	    out.println("    <input type=\"submit\" value=\"Submit Fact\">");
	    out.println("</form>");

	}

	private void updateSearchHistory(HttpSession session, ServletContext servContext, String searchText) {
	    String sessionAttName = "sessionSearchList";
	    String contextAttName = "contextSearchList";

	    // retrieve or create session based search history
	    ArrayList<String> searchList = (ArrayList<String>) session.getAttribute(sessionAttName);
	    if (searchList == null) {
	        searchList = new ArrayList<String>();
	        session.setAttribute(sessionAttName, searchList);
	    }

	    // retrieve or create context based search history
	    ArrayList<String> searchContextList = (ArrayList<String>) servContext.getAttribute(contextAttName);
	    if (searchContextList == null) {
	        searchContextList = new ArrayList<String>();
	        servContext.setAttribute(contextAttName, searchContextList);
	    }

	    // add new search text to both session and context search history
	    if (searchText != null && searchText.length() > 0) {
	        searchList.add(searchText);
	        searchContextList.add(searchText);
	    }

	    // remove the oldest searches if there are more than 5
	    if (searchList.size() > 5) {
	        searchList.remove(0);
	    }
	    if (searchContextList.size() > 5) {
	        searchContextList.remove(0);
	    }
	}

	private void printSearchResults(PrintWriter out, String searchText, String searchMode) {
	    if (searchText != null && !searchText.equals("")) {  // Received a search request
	        int searchModeVal = FactSearchMode.ALL_VAL;  // Default
	        if (searchMode != null && !searchMode.equals("")) {
	            searchModeVal = getSearchMode(searchMode);
	        }
	        FactList results = list.search(searchText, searchModeVal);
	        displaySearchResults(out, results);
	    }
	}

	private int getSearchMode(String searchMode) {
	    switch (searchMode) {
	        case "text":
	            return FactSearchMode.TEXT_VAL;
	        case "author":
	            return FactSearchMode.AUTHOR_VAL;
	        case "type":
	            return FactSearchMode.TYPE_VAL;
	        default:
	            return FactSearchMode.ALL_VAL;
	    }
	}

	private void displaySearchResults(PrintWriter out, FactList results) {
	    if (results.getSize() == 0) {
	        out.println("<p>Not Found!</p>");
	    } else {
	        out.println("<dl>");
	        for (int i = 0; i < results.getSize(); i++) {
	            Fact temp = results.getFact(i);
	            out.println("<dt>" + temp.getText() + "</dt>");
	            out.println("<dd>&mdash;" + temp.getAuthor() + "</dd>");
	            out.println("<dd>&mdash;" + temp.getType() + "</dd>");
	        }
	        out.println("</dl>");
	    }
	}

	private void printSearchHistory(PrintWriter out, HttpSession session, ServletContext servContext) {
	    ArrayList<String> searchList = (ArrayList<String>) session.getAttribute("sessionSearchList");
	    ArrayList<String> searchContextList = (ArrayList<String>) servContext.getAttribute("contextSearchList");
	    
	    out.println("<td width=100>&nbsp;</td>");
	    out.println("<td style=\"text-align:center\">");
	    out.println("  <span style=\"font-weight:bold;font-size:120%\">Search History</span>");
	    out.println("  <table border=1 style=\"background-color:MistyRose \">");
	    out.println("    <tr>");
	    out.println("    <td style=\"text-align:center\">");
	    out.println("    <span style=\"font-weight:bold;font-size:110%\">Your Searches</span>");
	    out.println("    <td style=\"text-align:center\">");
	    out.println("    <span style=\"font-weight:bold;font-size:110%\">Other Searches</span>");
	    out.println("    <tr>");
	    out.println("    <td style=\"text-align:left\">");
	    out.println("    <ol>");
	    
	    String searchTmp = "";
	    for (int i = 0; i < searchList.size(); i++){ // The ith search string
	    	searchTmp = searchList.get(i);
	    	out.println(" <li><a href=\"" + thisServlet + "?searchText=" +
	    	searchTmp + "&searchMode=both\" >"+searchTmp+"</a></li>");
	    }
	    	out.println(" </ol>");
	    	out.println(" <td style=\"text-align:left\">");
	    	out.println(" <ol>");
	    for (int i = 0; i < searchContextList.size(); i++){ // The ith search string
	    	searchTmp = searchContextList.get(i);
	    	out.println(" <li><a href=\"" + thisServlet + "?searchText=" +
	    	searchTmp + "&searchMode=both\" >"+searchTmp+"</a></li>");
	    }
	    out.println("    </ol>");
	    out.println("  </tr></table>");
	    out.println("</td></tr></table>");
	}

	/**
	 * print header, body, and footer
	 */
	private void printHeader(PrintWriter out) {
		out.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
		out.println("<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\">");
		out.println("<html xmlns=\"http://www.w3.org/1999/xhtml\" xml:lang=\"en\" lang=\"en\">");
		out.println("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=ISO-8859-1\" />");
		out.println("<head>");
		out.println(" <title>Software Engineering</title>");
		//out.println(" <script type=\"text/javascript\" src=\""+ jsFile +"\"></script>");
		out.println("</head>");

		out.println("<body onLoad=\"setFocus()\" bgcolor=\"AliceBlue\">");

	}

	private void printBody(PrintWriter out) throws ServletException, IOException{

		out.println("<center><h2>Robert L. Glass: Facts and Fallacies of Software Engineering</h2></center>");
		out.println("<hr/>");

		Fact temp = list.getRandomFact();
		out.println("<p><center>");
		out.println("<div style=\"width:800px; color:yellow; background-color:gray\">");
		out.println("<br/>&nbsp;&nbsp;&nbsp;&nbsp;" + temp.getText());
		out.println("<br/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&mdash;" + temp.getAuthor());
		out.println("<br/><br/><b><center>" + temp.getType() + "</b></center>");
		out.println("</div></center>");

		out.println("<br/>");
		out.println("<form name=\"random\" method=\"post\" action=\"" + thisServlet + "\" >");
		out.println("  <input type=\"submit\" value=\"Next\" name=\"submit\"/>");
		out.println("</form>");
		out.println("<hr/>");

		// print the main form
		// outer table: one row, one td for the form, one td for the last 5 searches
		out.println("<table>");
		out.println("<tr valign=\"top\"><td>");
		out.println("<form name=\"FactServlet\" method=\"post\" action=\"" + thisServlet + "\" >");
		out.println("  <table>");

		out.println("    <tr>");
		out.println("      <th>Search :</th>");
		out.println("      <td>");
		out.println("        <input type=\"text\" id=\"searchText\" name=\"searchText\" value=\"\" size=\"50\" />");
		out.println("      </td>");
		out.println("    </tr>");

		out.println("    <tr>");
		out.println("      <th>Mode :</th>");
		out.println("      <td>");
		out.println("        <input type=\"radio\" id=\"text\"  name=\"searchMode\" value=\"text\"/>");
		out.println("        <label for=\"text\">text</label>");
		out.println("        <input type=\"radio\" id=\"author\" name=\"searchMode\" value=\"author\"/>");
		out.println("        <label for=\"author\">author</label>");
		out.println("        <input type=\"radio\" id=\"type\" name=\"searchMode\" value=\"type\"/>");
		out.println("        <label for=\"type\">type</label>");		   
		out.println("        <input type=\"radio\" id=\"all\"   name=\"searchMode\" value=\"all\" checked=\"checked\"/>");
		out.println("        <label for=\"all\">all</label>");

		out.println("      </td>");
		out.println("    </tr>");

		out.println("    <tr>");
		out.println("      <th></th>");
		out.println("      <td align=\"center\">");
		out.println("        <input type=\"submit\" value=\"search\" name=\"submit\"/>");
		out.println("        <input type=\"reset\"  value=\"reset\"  name=\"reset\"/>");
		out.println("      </td>");
		out.println("    </tr>");

		out.println("  </table>");
		out.println("</form>");

	}

	private void printFooter(PrintWriter out) {
		out.println("</p>");
		out.println("</body>");
		out.println("</html>");
	}


}
