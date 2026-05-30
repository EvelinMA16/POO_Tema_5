using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace MenuPrincipal
{
    public partial class Edades : Form
    {
        public Edades()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {

            try
            {
                String texto = txEdad.Text;

                double edad = Double.Parse(texto);

                if (edad < 0)
                {
                    label2.Text = ("Error: la edad no puede ser negativa");
                    return;
                }

                label2.Text = ("Edad válida: " + edad);

            }
            catch (NumberFormatException ex)
            {
                label2.Text = ("Error: ingresa solo números");
            }
        }

        private void Edades_Load(object sender, EventArgs e)
        {

        }

        private void button2_Click(object sender, EventArgs e)
        {
            this.Close();
        }
    }
}


