package tacos;

<<<<<<< HEAD
import  java.math.BigDecimal;
=======
import java.math.BigDecimal;
>>>>>>> a3a44c001c9401a2dcd2b041b1e0944a7139bdf9
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor(access=AccessLevel.PRIVATE, force=true)
public class Ingredient {

  @Id
  private String id;
  private String name;
  private Type type;
  private BigDecimal price;

  public enum Type {
    WRAP, PROTEIN, VEGGIES, CHEESE, SAUCE, DRINK
  }

}
