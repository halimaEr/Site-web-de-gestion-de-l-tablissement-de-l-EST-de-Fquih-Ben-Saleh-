import React, { useState, useEffect } from 'react';
import { demandeServices } from '../../services/demandeServices';
import { countServices } from '../../services/countServices';

export default function AddDemande() {
    const [message, setMessage] = useState('');
    const [isTrue, setIstrue] = useState(false);
    const [etudiantInfo, setEtudiantInfo] = useState(null);

    const [demande, setDemande] = useState({
        typeDocument: ""
    });

    useEffect(() => {
        const tokenData = countServices.decoderToken();
        setEtudiantInfo({
            apogee: tokenData.apogee, 
        });
    }, []);
    console.log(etudiantInfo)

    const handleInput = (event) => {
        setDemande({
            ...demande,
            [event.target.name]: event.target.value
        });
    };

    const handleSubmit = (e) => {
        e.preventDefault();

        if (!etudiantInfo) {
            setMessage("Informations étudiant non chargées");
            setIstrue(false);
            return;
        }else{

        const today = new Date().toISOString().split('T')[0];

        const payload = {
            apogee: etudiantInfo.apogee,
            typeDocument: demande.typeDocument,
            dateDemande: today
        };
        console.log("puyy : "+etudiantInfo)

        demandeServices.ajouterDemande(payload)
            .then(res => {
                setMessage(res.data.message || "Demande envoyée avec succès");
                setIstrue(true);
            })
            .catch(err => {
                console.error("Erreur :", err);
                setMessage("Erreur d'envoi de la demande");
                setIstrue(false);
            });
        }
    };

  

    return (
        <section id='admin-add-filier-container-etudiant' className='admin-add-filier-container'>
            <div className='add-content'>
                <div className='title-add-filier'>
                    <h2>Envoyer une demande</h2>
                </div>
                {message && <p className={isTrue ? "true" : "false"}>{message}</p>}
                <form onSubmit={handleSubmit} className='form-add-filier'>
                    <select
                        className='input-add-filier input-add-module'
                        name="typeDocument"
                        value={demande.typeDocument}
                        onChange={handleInput}
                        required
                    >
                        <option value="">Veuillez choisir le type de demande</option>
                        <option value="ATTESTATION_DE_STAGE">Attestation de stage</option>
                        <option value="ATTESTATION_INSCRIPTION">Attestation d'inscription</option>
                    </select>
                    <button className='btnadd' type="submit">Envoyer</button>
                </form>
            </div>
        </section>
    );
}