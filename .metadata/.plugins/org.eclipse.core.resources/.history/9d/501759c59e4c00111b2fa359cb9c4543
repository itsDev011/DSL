package first;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.OutputStream;
import java.net.InetSocketAddress;

public class WebService {

    public static void main(String[] args) {

        try {

            // Create server on port 8000
            HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);

            // Create web service endpoint
            server.createContext("/add", new AddHandler());

            // Start server
            server.start();

            System.out.println("Server running at http://localhost:8000");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Handler class
    static class AddHandler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange) {

            try {

                // Read query parameters
                String query = exchange.getRequestURI().getQuery();

                String[] params = query.split("&");

                int a = Integer.parseInt(params[0].split("=")[1]);
                int b = Integer.parseInt(params[1].split("=")[1]);

                int result = a + b;

                String response = "Result = " + result;

                // Send response
                exchange.sendResponseHeaders(200, response.length());

                OutputStream os = exchange.getResponseBody();

                os.write(response.getBytes());

                os.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

//remove the file folder module-info.java
//properties->libraries->modulepath->Add library any >11
