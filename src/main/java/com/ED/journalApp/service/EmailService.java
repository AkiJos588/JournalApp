package com.ED.journalApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender javaMailSender;


    public void sendEmail(String to,String subject,String body)
    {
        try
        {
            SimpleMailMessage mail=new SimpleMailMessage();
            mail.setTo(to);
            mail.setFrom("testakhil782@gmail.com");
            mail.setSubject(subject);
            mail.setText(body);
            javaMailSender.send(mail);
            System.out.println("Sent Mail");
        }
        catch (Exception e)
        {
        }
    }




}
