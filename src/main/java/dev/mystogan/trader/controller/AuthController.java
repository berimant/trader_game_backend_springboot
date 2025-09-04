package dev.mystogan.trader.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.mystogan.trader.model.Trader;
import dev.mystogan.trader.repository.TraderRepository;


 @RestController
 @RequestMapping("/api")
public class AuthController {
 
    @Autowired
    private TraderRepository traderRepository;

    @PostMapping("/register")
    public ResponseEntity<String> registerTrader(@RequestBody Trader newTrader){
        if(traderRepository.findByUsername(newTrader.getUsername()).isPresent()){
            return new ResponseEntity<>("Username already exists", HttpStatus.BAD_REQUEST);

        }
        //save Trader 
        traderRepository.save(newTrader);
        return new ResponseEntity<>("Registration Succesfull ", HttpStatus.CREATED);
    }

    

}
