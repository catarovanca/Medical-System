package com.licence.digitalizareaFiselorMedicale.enums;

public enum RoleEnum {

        ADMIN("Admin"),
        DOCTOR("Doctor"),
        PATIENT("Patient");

        private final String roleName;

        // Constructor
        RoleEnum(String roleName) {
            this.roleName = roleName;
        }

        // Getter pentru numele rolului
        public String getRoleName() {
            return roleName;
        }

        // Poți adăuga și alte funcționalități, cum ar fi a verifica dacă un rol există
        public static RoleEnum fromString(String roleName) {
            for (RoleEnum role : RoleEnum.values()) {
                if (role.getRoleName().equalsIgnoreCase(roleName)) {
                    return role;
                }
            }
            throw new IllegalArgumentException("Unknown role: " + roleName);
        }
    }


