package models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class MeResponse {

    private int id;

    private String username;

    private String email;

    private String firstName;

    private String lastName;

    private String gender;

    private String image;

}
