package com.licence.digitalizareaFiselorMedicale.entity;

import jakarta.persistence.*;

@Entity //marcheaza clasa ca entitate de baza de date
@Table(name = "role") //specifică numele tabelului
public class RoleModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //seteaza cheia primara auto-incrementata
    private int id;
    private String name;

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
