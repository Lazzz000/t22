package com.jpa.modelo;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;

import org.eclipse.persistence.internal.jpa.parsing.TemporalLiteralNode.TemporalType;


@Entity
@Table(name="TBL_PRODUCTOT2")
public class ProductoT2 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int IDPRODUCTOT2;
    private String NOMBRET2;
    private Double PRECIOT2;
    private Double CANTIDADT2;
    private String NROLOTET2;
    private String DESCRIPCIONT2;
    private String ESTADOT2;
  
    private Date FECHAVENCIMT2;
    
    private Date FECHAFABRIT2;

    public ProductoT2() {}

    // Getters y Setters...
    public int getIDPRODUCTOT2() { return IDPRODUCTOT2; }
    public void setIDPRODUCTOT2(int iDPRODUCTOT2) { IDPRODUCTOT2 = iDPRODUCTOT2; }
    public String getNOMBRET2() { return NOMBRET2; }
    public void setNOMBRET2(String nOMBRET2) { NOMBRET2 = nOMBRET2; }
    public Double getPRECIOT2() { return PRECIOT2; }
    public void setPRECIOT2(Double pRECIOT2) { PRECIOT2 = pRECIOT2; }
    public Double getCANTIDADT2() { return CANTIDADT2; }
    public void setCANTIDADT2(Double cANTIDADT2) { CANTIDADT2 = cANTIDADT2; }
    public String getNROLOTET2() { return NROLOTET2; }
    public void setNROLOTET2(String nROLOTET2) { NROLOTET2 = nROLOTET2; }
    public String getDESCRIPCIONT2() { return DESCRIPCIONT2; }
    public void setDESCRIPCIONT2(String dESCRIPCIONT2) { DESCRIPCIONT2 = dESCRIPCIONT2; }
    public String getESTADOT2() { return ESTADOT2; }
    public void setESTADOT2(String eSTADOT2) { ESTADOT2 = eSTADOT2; }
    public Date getFECHAVENCIMT2() { return FECHAVENCIMT2; }
    public void setFECHAVENCIMT2(Date fECHAVENCIMT2) { FECHAVENCIMT2 = fECHAVENCIMT2; }
    public Date getFECHAFABRIT2() { return FECHAFABRIT2; }
    public void setFECHAFABRIT2(Date fECHAFABRIT2) { FECHAFABRIT2 = fECHAFABRIT2; }
}
