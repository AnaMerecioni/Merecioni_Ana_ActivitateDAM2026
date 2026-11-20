package com.example.seminar4;

import android.graphics.Bitmap;

public class ImaginiMasina {
    private String textAfisat;
    private String urlImagine; // de unde descarc poza
    private String link;       // pagina cu detalii (WebView)
    private Bitmap imag;       // poza descarcata, la inceput null

    public ImaginiMasina(String textAfisat, String urlImagine, String link) {
        this.textAfisat = textAfisat;
        this.urlImagine = urlImagine;
        this.link = link;
    }

    public String getTextAfisat() { return textAfisat; }
    public void setTextAfisat(String textAfisat) { this.textAfisat = textAfisat; }

    public String getUrlImagine() { return urlImagine; }
    public void setUrlImagine(String urlImagine) { this.urlImagine = urlImagine; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }

    public Bitmap getImag() { return imag; }
    public void setImag(Bitmap imag) { this.imag = imag; }
}
