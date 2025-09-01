package com.sabs.ELX_backend.Models;
import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)//basically i am implementing autogenreation of identities
    private int id;
    private String name;
    private String description;
    private String brand;
    private BigDecimal price;
    private String category;
    //Dates are handled in UI itself
    //@JsonFormat(shape=JsonFormat.Shape.STRING,pattern="dd-MM-yyyy") // i am making use of jackson in the background to get me the json format date to string that too in tyhe required pattern . jackson helps converting the JSON to Objects
    private Date realeasDate;
    private boolean productAvailable;
    private int stockQuantity;
    //images 
    private String imageName;
    private String imageType;
    
    // Usually Image is Stored on Cloud and then that url is used to render . but it can also be stored in Database as Byte Array
    @Lob // this is not Blob (Binary Large Object) - > Lob - > Large Object
    private byte[] imageData;


}
