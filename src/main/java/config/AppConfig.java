/* There are three types of zConfiguration in the Spring

1. By XML
2. By Java Based config
3. By Annotation

Firstly we did config using XML however now we will do config through Java
 */

package config;

import com.allmeen.Alien;
import com.allmeen.Computer;
import com.allmeen.Desktop;
import com.allmeen.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;


@Configuration
@ComponentScan("com.Allmeen")
public class AppConfig {

    // Due to the use of Configuration and Component Scan annotation the below code is not required
//
//   @Bean
//    public Alien alien(@Autowired Computer com){ // In the latest version even if you do not mention autowire it will work
//         Alien obj = new Alien();
//         obj.setAge(25);
//         obj.setCom(com);
//         return obj;
//    }
//
//
//    @Bean(name = "com2") // customizing the bean name
//   // @Bean(name = {"com2", "desktop1","beast"}) // for providing multiple names you may use array
//
//   // @Scope("prototype") //if singleton is used only one object will be created for Desktop however when prototype is used two different object will be created and you can test it by constructor two time it will be called
//    public Desktop desktop(){
//        return new Desktop();
//    }
//
//    @Bean
//    @Primary // Primary Annotation is used for giving the preference to any class object
//    public Laptop laptop(){
//        return new Laptop();
//    }
}
