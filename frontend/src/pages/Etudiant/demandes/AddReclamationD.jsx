import React, { useState, useEffect } from 'react';
import { demandeServices } from '../../services/demandeServices';
import { countServices } from '../../services/countServices';

export default function AddReclamationD() {
    const [message, setMessage] = useState('');
    const [isTrue, setIstrue] = useState(false);
    const [etudiantInfo, setEtudiantInfo] = useState(null);

    const [reclamation, setReclamation] = useState({
        typeDocument: "",
        message: ""
    });

    useEffect(() => {
        try {
            const tokenData = countServices.decoderToken();
            setEtudiantInfo({
                username: tokenData.sub,
                apogee: tokenData.apogee, 
                cin: tokenData.cin        
            });
        } catch (err) {
            console.error("Erreur décodage token", err);
            setMessage("Session invalide");
            setIstrue(false);
        }
    }, []);

    const handleInput = (event) => {
        setReclamation({
            ...reclamation,
            [event.target.name]: event.target.value
        });
    };

    const handleSubmit = (e) => {
        e.preventDefault();

        if (!etudiantInfo || !reclamation.typeDocument.trim() || !reclamation.message.trim()) {
            setMessage("Veuillez remplir tous les champs correctement");
            setIstrue(false);
            return;
        }

        const today = new Date().toISOString().split('T')[0];

        const payload = {
            username: etudiantInfo.username,
            apogee: etudiantInfo.apogee,
            cin: etudiantInfo.cin,
            typeDocument: reclamation.typeDocument,
            message: reclamation.message,
            dateReclamation: today 
        };

        demandeServices.ajouterReclamation(payload)
            .then(res => {
                setMessage(res.data.message || "Réclamation envoyée avec succès");
                setIstrue(true);
                setReclamation({ typeDocument: "", message: "" });
            })
            .catch(err => {
                console.error("Erreur :", err);
                setMessage("Erreur lors de l'envoi de la réclamation");
                setIstrue(false);
            });
    };

    if (!etudiantInfo) {
        return <div className="loading">Chargement des informations...</div>;
    }

    return (
        <section id='admin-add-filier-container-etudiant' className='admin-add-filier-container'>
            <div className='add-content'>
                <div className='title-add-filier'>
                    <h2>Envoyer une Réclamation</h2>
                </div>
                {message && <p className={isTrue ? "true" : "false"}>{message}</p>}
                <form onSubmit={handleSubmit} className='form-add-filier'>
                    <select
                        className='input-add-filier input-add-module'
                        name="typeDocument"
                        value={reclamation.typeDocument}
                        onChange={handleInput}
                        required
                    >
                        <option value="">Veuillez choisir le type de document</option>
                        <option value="ATTESTATION_DE_STAGE">Attestation de stage</option>
                        <option value="ATTESTATION_INSCRIPTION">Attestation d'inscription</option>
                    </select>
                    <textarea
                        className='input-add-filier input-add-module'
                        name='message'
                        value={reclamation.message}
                        onChange={handleInput}
                        placeholder='Votre message...'
                        required
                    />
                    <button className='btnadd' type="submit">Envoyer</button>
                </form>
            </div>
        </section>
    );
}