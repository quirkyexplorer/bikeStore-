package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (partRepository.count()==0) {
            InhousePart i= new InhousePart();
            i.setPartId(100);
            i.setPrice(35.00);
            i.setName("premium bike headlamp");
            i.setInv(5);
            i.setMinInv(1);
            i.setMaxInv(10);
            partRepository.save(i);

            InhousePart i2= new InhousePart();
            i2.setPartId(101);
            i2.setPrice(35.00);
            i2.setName("Premium bike seat");
            i2.setInv(3);
            i2.setMinInv(1);
            i2.setMaxInv(10);
            partRepository.save(i2);

            InhousePart i3= new InhousePart();
            i3.setPartId(102);
            i3.setPrice(65.00);
            i3.setName("premium bike wheels");
            i3.setInv(6);
            i3.setMinInv(1);
            i3.setMaxInv(10);
            partRepository.save(i3);
        }

        if (outsourcedPartRepository.count()==0) {

            OutsourcedPart o= new OutsourcedPart();
            o.setCompanyName("Trek");
            o.setName("bike helmet");
            o.setInv(5);
            o.setPrice(20.0);
            o.setMinInv(1);
            o.setMaxInv(10);
            outsourcedPartRepository.save(o);

            OutsourcedPart o2 = new OutsourcedPart();
            o2.setCompanyName("Trek");
            o2.setName("premium bike braking system");
            o2.setInv(5);
            o2.setPrice(200.00);
            o2.setMinInv(1);
            o2.setMaxInv(10);
            outsourcedPartRepository.save(o2);
        }



       /*
        OutsourcedPart o= new OutsourcedPart();
        o.setCompanyName("Western Governors University");
        o.setName("out test");
        o.setInv(5);
        o.setPrice(20.0);
        o.setId(100L);
        outsourcedPartRepository.save(o);
        OutsourcedPart thePart=null;
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            if(part.getName().equals("out test"))thePart=part;
        }

        System.out.println(thePart.getCompanyName());
        */


        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            //System.out.println(part.getName()+" "+part.getCompanyName());
        }

        /*
        Product bicycle= new Product("bicycle",100.0,15);
        Product unicycle= new Product("unicycle",100.0,15);
        productRepository.save(bicycle);
        productRepository.save(unicycle);
        */


        if ( productRepository.count()==0) {
            Product bike1= new Product("Cannondale",100.0,15);
            Product bike2= new Product("Trek",100.0,15);
            Product bike3= new Product("Huffy",300.0,15);
            Product bike4= new Product("BMX",100.0,15);
            Product bike5= new Product("KTM",100.0,15);
            productRepository.save(bike1);
            productRepository.save(bike2);
            productRepository.save(bike3);
            productRepository.save(bike4);
            productRepository.save(bike5);
        }



//        System.out.println("Started in Bootstrap");
//        System.out.println("Number of Products"+productRepository.count());
//        System.out.println(productRepository.findAll());
//        System.out.println("Number of Parts"+partRepository.count());
//        System.out.println(partRepository.findAll());

    }
}
