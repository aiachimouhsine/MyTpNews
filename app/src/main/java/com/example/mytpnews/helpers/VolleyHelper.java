package com.example.mytpnews.helpers;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

public class VolleyHelper { // this classe will manage all network request in the app
    private static VolleyHelper instance;
    private RequestQueue requestQueue;// this is like a box that send request to intenet
    private static Context ctx; //we nned context to create teh requestqueu

    private VolleyHelper(Context context){
        ctx = context;
        requestQueue = getRequestQueue(); // initialize queu

    }


    public static synchronized VolleyHelper getInstance(Context context){ ///  this methd return teh single instance of VolleyHelper
        if(instance == null){
            instance = new VolleyHelper(context);
        }
        return instance;


    }

    public RequestQueue getRequestQueue(){ // this methd create the request queue
        if(requestQueue == null) {
            requestQueue = Volley.newRequestQueue(ctx.getApplicationContext());
        }
        return requestQueue;
    }

    public <T> void addToRequestQueue(Request<T> req){ // this method add request to the queue
        getRequestQueue().add(req); // send request to queue
    }



}
