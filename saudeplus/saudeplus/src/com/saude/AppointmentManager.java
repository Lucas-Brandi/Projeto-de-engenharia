package com.saude;
import java.util.*;
import java.io.*;

public class AppointmentManager {
    private List<Appointment> list = new ArrayList<>();
    private File store;

    public AppointmentManager(){
        store = new File(System.getProperty("user.home"), ".saude_appts.json");
        load();
    }

    public List<Appointment> all(){ return list; }

    public void add(Appointment a){
        list.add(a);
        save();
    }

    public void save(){
        try(PrintWriter w = new PrintWriter(store)){
            w.println("[");
            for(int i=0;i<list.size();i++){
                Appointment a = list.get(i);
                String obj = String.format(
                        "  {\"doctor\":\"%s\",\"hospital\":\"%s\",\"date\":\"%s\",\"phone\":\"%s\",\"email\":\"%s\",\"taken\":%s}",
                        escape(a.getDoctor()),
                        escape(a.getHospital()),
                        escape(a.getDate()),
                        escape(a.getPhone()),
                        escape(a.getEmail()),
                        a.isTaken() ? "true" : "false"
                );
                w.print(obj);
                if(i<list.size()-1) w.println(",");
                else w.println();
            }
            w.println("]");
        } catch(Exception ex){}
    }

    private String escape(String s){
        return s==null ? "" : s.replace("\\","\\\\").replace("\"","\\\"");
    }

    public void load(){
        list.clear();

        if(!store.exists()) {
            list.add(new Appointment("Jane Cooper","SUS","2025-11-25","(225) 555-0118","jane@microsoft.com", false));
            list.add(new Appointment("Floyd Miles","Unimed","2025-11-26","(205) 555-0100","floyd@yahoo.com", true));
            save();
            return;
        }

        try(BufferedReader r = new BufferedReader(new FileReader(store))){
            StringBuilder sb = new StringBuilder();
            String line;
            while((line=r.readLine()) != null) sb.append(line);

            String s = sb.toString().trim();

            if(s.startsWith("[")) s = s.substring(1);
            if(s.endsWith("]")) s = s.substring(0, s.length()-1);

            String[] items = s.split("\\},\\{");

            for(String it : items){
                it = it.replace("{", "").replace("}", "");

                String doctor = extractString(it, "doctor");
                String hospital = extractString(it, "hospital");
                String date = extractString(it, "date");
                String phone = extractString(it, "phone");
                String email = extractString(it, "email");
                boolean taken = extractBoolean(it, "taken");

                if(doctor != null)
                    list.add(new Appointment(doctor, hospital, date, phone, email, taken));
            }

        } catch(Exception ex){}
    }

    private String extractString(String src, String key){
        String token = "\"" + key + "\":\"";
        int i = src.indexOf(token);
        if(i < 0) return null;

        int start = i + token.length();
        int end = src.indexOf("\"", start);
        if(end < 0) return null;

        return src.substring(start, end);
    }

    private boolean extractBoolean(String src, String key){
        String token = "\"" + key + "\":";
        int i = src.indexOf(token);
        if(i < 0) return false;

        int start = i + token.length();

        return src.startsWith("true", start);
    }

    // 🔥 NOVAS FUNÇÕES REAIS PARA O HOME

    public int countPending(){
        int c = 0;
        for(Appointment a : list){
            if(!a.isTaken()) c++;
        }
        return c;
    }

    public int countMonthly(){
        return list.size(); // você pode depois fazer lógica real
    }

    public int countWeekly(){
        return list.size(); // idem
    }
}

