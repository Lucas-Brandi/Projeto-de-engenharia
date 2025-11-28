package com.saude;
import java.io.*;

public class User {
    private String name;
    private String role;
    private String email;

    public User(String name, String role, String email){
        this.name=name; this.role=role; this.email=email;
    }
    public String getName(){return name;}
    public String getRole(){return role;}
    public String getEmail(){return email;}
    public void setName(String n){name=n;}
    public void setEmail(String e){email=e;}

    public static User loadOrDefault(){
        File f = new File(System.getProperty("user.home"), ".saude_user.json");
        if(f.exists()){
            try(BufferedReader r = new BufferedReader(new FileReader(f))){
                String s = r.readLine();
                // very simple parse
                String name = extract(s, "name");
                String role = extract(s, "role");
                String email = extract(s, "email");
                if(name!=null) return new User(name, role==null?"Paciente":role, email==null?"":email);
            }catch(Exception ex){}
        }
        return new User("Miguel Farabel0","Paciente","miguel@example.com");
    }
    public void save(){
        File f = new File(System.getProperty("user.home"), ".saude_user.json");
        try(PrintWriter w = new PrintWriter(f)){
            w.println("{\"name\":\""+name+"\",\"role\":\""+role+"\",\"email\":\""+email+"\"}");
        }catch(Exception ex){}
    }
    private static String extract(String s, String key){
        if(s==null) return null;
        int i = s.indexOf("\""+key+"\":");
        if(i<0) return null;
        int q = s.indexOf('"', i + key.length()+3);
        if(q<0) return null;
        int q2 = s.indexOf('"', q+1);
        if(q2<0) return null;
        return s.substring(q+1, q2);
    }
}
