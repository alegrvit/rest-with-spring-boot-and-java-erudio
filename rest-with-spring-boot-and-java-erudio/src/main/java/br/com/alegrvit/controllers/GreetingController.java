package br.com.alegrvit.controllers;

import br.com.alegrvit.model.Greeting;
import br.com.alegrvit.model.Vitor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class GreetingController {

    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();
    private final AtomicLong counterVitor = new AtomicLong();

    @RequestMapping("/greeting")
    public Greeting greeting(
            @RequestParam(value="name", defaultValue="Word") String name){
        return new Greeting(counter.incrementAndGet(), String.format(template, name));
    }

    @RequestMapping("/greetingVitor")
    public Vitor greetingVitor(
            @RequestParam(value="valor", defaultValue="1") String valor
        ){
        int valorInt  = Integer.parseInt(valor);
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.add(Calendar.DATE, valorInt*-1);
        return new Vitor(counterVitor.incrementAndGet(), cal.getTime());
    }

}
