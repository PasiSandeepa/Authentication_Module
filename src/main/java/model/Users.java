package model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Users {
    private  String fristName;
    private  String lastName;
    private String email;
    private String password;
}
