package chatbot;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
public @interface AiColDesc {
  String value() default "";
}


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\chatbot\AiColDesc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */