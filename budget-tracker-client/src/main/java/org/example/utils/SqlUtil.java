package org.example.utils;

import com.google.gson.JsonObject;
import org.example.models.User;

import java.io.IOException;
import java.net.HttpURLConnection;

public class SqlUtil {
    // get
    public static User getUserByEmail(String userEmail){
        // authenticate email and password
        HttpURLConnection conn = null;
        try{
            conn = ApiUtil.fetchApi(
                    "/api/v1/user?email=" + userEmail,
                    ApiUtil.RequestMethod.GET, null
            );
            if(conn.getResponseCode() != 200){
                System.out.println("Error(getUserByEmail): " +  conn.getResponseCode());
                return null;
            }

            String userDataJson = ApiUtil.readApiResponse(conn);
            System.out.println(userDataJson);

        }catch(IOException e){
            e.printStackTrace();
        }finally {
            if(conn != null)
                conn.disconnect();
        }

        return null;
    }


    // post
    public static boolean postLoginUser(String email, String password){
        // authenticate email and password
        HttpURLConnection conn = null;
        try{
            conn = ApiUtil.fetchApi(
                    "/api/v1/user/login?email=" + email + "&password=" + password,
                    ApiUtil.RequestMethod.POST, null
            );

            if(conn.getResponseCode() != 200){
                return false;
            }

        }catch(IOException e){
            e.printStackTrace();
        }finally {
            if(conn != null)
                conn.disconnect();
        }

        return true;
    }


    public static boolean postCreateUser(JsonObject userData){
        HttpURLConnection conn = null;
        try{
            conn = ApiUtil.fetchApi(
                    "/api/v1/user",
                    ApiUtil.RequestMethod.POST,
                    userData
            );

            if(conn.getResponseCode() != 200){
                return false; // failed to create an account
            }
        }catch (IOException e){
            e.printStackTrace();
        }finally{
            if(conn != null)
                conn.disconnect();
        }

        return true; // the account was successfully created and stored into our database
    }
}
