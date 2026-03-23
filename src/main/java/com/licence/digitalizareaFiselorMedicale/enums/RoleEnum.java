package com.licence.digitalizareaFiselorMedicale.enums;

//enum-ul ma ajuta sa lucrez mai curat cu rolurile
//(in loc sa scriu "Admin" peste tot folosesc RoleEnum.ADMIN)
public enum RoleEnum {

    //definesc 3 roluri:
        ADMIN("Admin"),
        DOCTOR("Doctor"),
        PATIENT("Patient");

        private final String roleName;

        //Constructor
        //fiecare rol primeste un nume propriu
        //roleName este final, adica nu se mai schimba dupa ce enumul este creat
        RoleEnum(String roleName) {
            this.roleName = roleName;
        }

        //Getter pentru a returna numele rolului
        public String getRoleName() {
            return roleName;
        }

        //metoda care transforma un text intr-o valoare din enum
        //daca primesc "admin", "Admin" sau "ADMIN" metoda cauta in toate valorile enum-ului si intoarce RoleEnum.ADMIN
        public static RoleEnum fromString(String roleName) {
            for (RoleEnum role : RoleEnum.values()) {
                if (role.getRoleName().equalsIgnoreCase(roleName)) {
                    return role;
                }
            }
            //daca textul nu corespunde cu niciun rol, arunca o exceptie
            throw new IllegalArgumentException("Unknown role: " + roleName);
        }
    }


