using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace MenuPrincipal
{
    public partial class Texto : Form
    {
        public Texto()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {

            try
            {
                String texto = tfTexto.Text;
                if (System.Text.RegularExpressions.Regex.IsMatch(texto, ".*\\d.*"))
                {
                    throw new Exception("ingresa solo texto");
                }
                label3.Text = ("Texto valido");
            }
            catch (Exception ex)
            {
                label3.Text = (ex.Message);
            }

        }

        private void button2_Click(object sender, EventArgs e)
        {
            this.Close();
        }
    }
}

