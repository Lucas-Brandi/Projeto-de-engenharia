package com.saude;
public class Appointment {
    private String doctor;
    private String hospital;
    private String date;
    private String phone;
    private String email;
    private boolean taken;

    public Appointment(String doctor, String hospital, String date, String phone, String email, boolean taken){
        this.doctor=doctor; this.hospital=hospital; this.date=date; this.phone=phone; this.email=email; this.taken=taken;
    }
    public String getDoctor(){return doctor;}
    public String getHospital(){return hospital;}
    public String getDate(){return date;}
    public String getPhone(){return phone;}
    public String getEmail(){return email;}
    public boolean isTaken(){return taken;}
    public void setTaken(boolean t){taken=t;}
}
