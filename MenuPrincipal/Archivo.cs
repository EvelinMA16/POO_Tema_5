using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace MenuPrincipal
{
    public partial class Archivo : Form
    {
        public Archivo()
        {
            InitializeComponent();
        }

        private void label1_Click(object sender, EventArgs e)
        {

        }




        private void button1_Click(object sender, EventArgs e)
        {
            try
            {

                String nombre = txDatos.Text;
                if (nombre.Equals("datos"))
                {
                    label3.Text = " Archivo encontrado";

                }
                else
                {
                    throw new Exception(" Archivo no encontrado");
                }


            }
            catch (Exception)
            {
                label3.Text = ("Error: No se encontro ningun archivo");
            }
        }

        private void button2_Click(object sender, EventArgs e)
        {
            this.Close();
        }
    }
}



