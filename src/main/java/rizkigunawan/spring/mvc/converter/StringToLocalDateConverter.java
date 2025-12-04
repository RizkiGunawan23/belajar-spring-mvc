package rizkigunawan.spring.mvc.converter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

// Spring akan otomatis register class ini sebagai bean untuk validator.
// Hal ini terjadi karena ada anotasi @Component dan implements Converter.
// Segala request yang masuk yang diterima dengan tipe data LocalDate, maka akan
// otomatis dikonversi dari String menjadi LocalDate dengan menjalankan method convert ini.
@Component
@Slf4j
public class StringToLocalDateConverter implements Converter<String, LocalDate> {
    
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    @Override
    public LocalDate convert(String source) {
        return LocalDate.parse(source, dateFormatter);
    }

}
