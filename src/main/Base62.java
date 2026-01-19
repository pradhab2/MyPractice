package main;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Base62 {
    Long counter=9000000L;
    String s="0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    Map<String,Long> urlToIndex=new HashMap();
    Map<Long,String> indexToUrl=new HashMap();

    // Encode the long URL to shorten url
    public String encode(String longUrl){
        String coreEncStr=longUrl.substring(longUrl.lastIndexOf(".com/")+4);
        String domainNm=longUrl.substring(0,longUrl.lastIndexOf(".com/"));

        if(urlToIndex.containsKey(coreEncStr)){
            return domainNm+".com/"+ base62Enc(urlToIndex.get(coreEncStr));
        }
        else {
            indexToUrl.put(counter,coreEncStr);
            urlToIndex.put(coreEncStr,counter);
            counter++;
            return domainNm+".com/"+ base62Enc(urlToIndex.get(coreEncStr));
        }
    }

    // Decode from shorten url to longUrl

    public String decode(String shortUrl){
        String domainNm=shortUrl.substring(0,shortUrl.lastIndexOf("/"));
//        System.out.println("Domain Name: "+domainNm);
        String base62Encoded=shortUrl.substring(shortUrl.lastIndexOf("/")+1);
        long decode=0;
        for (int i=0; i< base62Encoded.length(); i++){
            decode=decode*62+s.indexOf(""+base62Encoded.charAt(i));
        }
        return domainNm+"/"+indexToUrl.get(decode);
        }

    public String base62Enc(Long inp) {
        StringBuilder sb = new StringBuilder();
        while (inp != 0) {
            sb.append(s.charAt((int) (inp % 62)));
            inp /= 62;

        }
        while (sb.length() < 6) {
            sb.append(0);
        }
        return sb.reverse().toString();


    }

    public static void main(String[] args) {
        Base62 bs = new Base62();

        while (true) {
            System.out.print("Select from below options: \n 1: To Encode \n 2: To Decode\n");
            Scanner in = new Scanner(System.in);
            String s = in.nextLine();

            if (s.isEmpty() ) {
                break;
            }
            else if(s.equals("1")) {
                System.out.println("Enter the Long Url");
                String inp = in.nextLine();
                bs.encode(inp);
                System.out.println("Value of Short URL is: "+bs.encode(inp));
            }
            else if (s.equals("2")){
                System.out.println("Enter the Short Url");
                String inp2 = in.nextLine();
                System.out.println("The decoded Long URL is: "+bs.decode(inp2));
            }


        }

    }




}
