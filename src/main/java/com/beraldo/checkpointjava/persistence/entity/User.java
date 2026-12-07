package com.beraldo.checkpointjava.persistence.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String email;

    private boolean status;

    // um usuário pode ter várias reservas feita no nome dele
    @OneToMany(mappedBy = "user")
    private List<Reservation> reservationList;

    public User(String nome, String email){
        if(nome.isBlank()){
            throw new IllegalArgumentException("Name can not be empty");
        }
        this.name = nome;
        this.email = email;
        this.status = true;
    }

    // protected para o jpa poder usar
    protected User() { }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void update(String name, String email){
        this.name = name;
        this.email = email;
    }

    public void activate() {
        if(!status){
            status = true;
        }
    }
    public void deativate(){
        if(status){
            status = false;
        }
    }
}
