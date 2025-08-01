package payload;

import java.util.Date;

public class ErrorDto {


    private String message;

    private String url;

    private Date date;

    public String getMessage() {
        return message;
    }

    public String getUrl() {
        return url;
    }

    public Date getDate() {
        return date;
    }

    public ErrorDto(String message, Date date, String url){

        this.message=message;
        this.date=date;
        this.url=url;


    }
}
