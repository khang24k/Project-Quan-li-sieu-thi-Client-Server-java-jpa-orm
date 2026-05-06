package network;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Response implements Serializable {
    private static final long serialVersionUID = 1L;
    private int status; // 200 for OK, 400 for Bad Request, 500 for Internal Server Error
    private String message;
    private Object data;
}
