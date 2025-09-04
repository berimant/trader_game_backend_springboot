package dev.mystogan.trader.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "traders")
@Data
public class Trader {
    
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(unique = true, nullable = false)
private String username;

@Column(nullable = false)
private String password;

private Integer level = 1;
private Long gold = 1000L;
private Long experience = 0L;

}
