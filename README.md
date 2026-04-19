

# WESTERN GOVERNORS UNIVERSITY 

Create a README file that includes notes describing where in the code to find
the changes you made for each of parts C to J
. Each note should include the prompt, file name, line number, and change.

##  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.
### part C
added the following line to the header tag in line 18, file -> mainscreen.html.

``` <h1>Shop Daniel's Shop</h1>```\

##  Part D  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.

added about.html file to the project.  creatd lines 1 - 54.  
added AboutController.java file to the project, line 1 - 15.

### part E

modified BootStrapData.java file to include the following lines 43 - 83:
```
if (partRepository.count()==0) {
InhousePart i= new InhousePart();
i.setPartId(100);
i.setPrice(35.00);
i.setName("premium bike headlamp");
i.setInv(5);
partRepository.save(i);

            InhousePart i2= new InhousePart();
            i2.setPartId(101);
            i2.setPrice(35.00);
            i2.setName("Premium bike seat");
            i2.setInv(3);
            partRepository.save(i2);

            InhousePart i3= new InhousePart();
            i3.setPartId(102);
            i3.setPrice(65.00);
            i3.setName("premium bike wheels");
            i3.setInv(6);
            partRepository.save(i3);
        }

        if (outsourcedPartRepository.count()==0) {

            OutsourcedPart o= new OutsourcedPart();
            o.setCompanyName("Trek");
            o.setName("bike helmet");
            o.setInv(5);
            o.setPrice(20.0);

            outsourcedPartRepository.save(o);

            OutsourcedPart o2 = new OutsourcedPart();
            o2.setCompanyName("Trek");
            o2.setName("premium bike braking system");
            o2.setInv(5);
            o2.setPrice(200.00);

            outsourcedPartRepository.save(o2);
        }
```

and line 118 - 129

``` 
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
```
### part F

prompt:  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
The “Buy Now” button must be next to the buttons that update and delete products.

    modified mainscreen.html
        added lines 87

Prompt: The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts. 
    created file BuyProductController.java
    added lines 1- 49
    line 42 dec the inventory of the product by one.
    line 43 save the product.

Prompt: Display a message that indicates the success or failure of a purchase.
    added line 34 - 37 returns the failure page 
    creatd Failure.html file
    lines 1 - 18 displays the failure message.
    
### part G 
 
Prompt: Modify the parts to track maximum and minimum inventory by doing the following:

    Prompt: Add additional fields to the part entity for maximum and minimum inventory.
        modified Part.java 
            added lines 34 - 39, 48, 52, 53, 56, 61, 62, 105 - 112

    Prompt: Modify the sample inventory to include the maximum and minimum fields.
        modified BootStrapData.java file
            added lines 49, 50, 58, 59, 67, 68, 79, 80, 88, 89. 

    Prompt: Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
        modified InhousePartForm.html
            added lines 26 - 38
        
        modified OutsourcedPartForm.java  
            added lines 27 - 39

        modified mainscreen.html
            added lines 40 - 41, 51 -52

    Prompt: Rename the file the persistent storage is saved to.
        modified application.properties file
            modified line 6 changed the last number of file

    Prompt: Modify the code to enforce that the inventory is between or at the minimum and maximum value.

        created ValidInventory.java  file 
            added lines 1 - 24 

        created InventoryValidator.java
            added lines 1 - 45 


### part H 


    Prompt Add validation for between or at the maximum and minimum fields. The validation must include the following:
        Prompt: Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.

            modified InhousePartForm.html
                added lines 26 - 38
            
            modified OutsourcedPartForm.java  
                added lines 27 - 39
        
        Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
            created Out-of-parts-error.html lines 1 - 12
                modified AddProductController lines 83 - 89

        Display error messages when adding and updating parts if the inventory is greater than the maximum.
            
            modified InhousePartForm.html
                added lines 26 - 38
            
            modified OutsourcedPartForm.java  
                added lines 27 - 39

### Part I
    prompt:  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.

        modified PartTest.java 
            added lines 104 - 138

### Part J 
    Prompt: Remove the class files for any unused validators in order to clean your code.
            deleted DeletePartValidator.java 

### Part k
    Promp: Demonstrate professional communication in the content and presentation of your submission.
            revision of code 
        
