--
-- PostgreSQL database dump
--

\restrict a5LedBToir8qFC80s2IN3bgxTk4ylmWXuI7osnAfUFNaVp6XnPSsAPfUunWUmVd

-- Dumped from database version 18.0
-- Dumped by pg_dump version 18.0

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Name: pgcrypto; Type: EXTENSION; Schema: -; Owner: -
--

CREATE EXTENSION IF NOT EXISTS pgcrypto WITH SCHEMA public;


--
-- Name: EXTENSION pgcrypto; Type: COMMENT; Schema: -; Owner: 
--

COMMENT ON EXTENSION pgcrypto IS 'cryptographic functions';


SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: about; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.about (
    id integer NOT NULL,
    description_fr text,
    description_en text,
    opening_fr text,
    opening_en text
);


ALTER TABLE public.about OWNER TO postgres;

--
-- Name: about_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.about_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.about_id_seq OWNER TO postgres;

--
-- Name: about_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.about_id_seq OWNED BY public.about.id;


--
-- Name: admin; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.admin (
    id integer NOT NULL,
    username character varying(100) NOT NULL,
    password_hash character varying(255) NOT NULL
);


ALTER TABLE public.admin OWNER TO postgres;

--
-- Name: admin_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.admin_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.admin_id_seq OWNER TO postgres;

--
-- Name: admin_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.admin_id_seq OWNED BY public.admin.id;


--
-- Name: formation; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.formation (
    id integer NOT NULL,
    year character varying(20),
    title_fr character varying(255),
    title_en character varying(255),
    description_fr text,
    description_en text
);


ALTER TABLE public.formation OWNER TO postgres;

--
-- Name: formation_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.formation_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.formation_id_seq OWNER TO postgres;

--
-- Name: formation_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.formation_id_seq OWNED BY public.formation.id;


--
-- Name: navbar; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.navbar (
    id integer NOT NULL,
    page character varying(100),
    link character varying(100),
    title_fr character varying(200),
    title_en character varying(200)
);


ALTER TABLE public.navbar OWNER TO postgres;

--
-- Name: navbar_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.navbar_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.navbar_id_seq OWNER TO postgres;

--
-- Name: navbar_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.navbar_id_seq OWNED BY public.navbar.id;


--
-- Name: projects; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.projects (
    id integer NOT NULL,
    title_fr character varying(255),
    title_en character varying(255),
    image character varying(255),
    description_fr text,
    description_en text,
    tags_fr text[],
    tags_en text[],
    github character varying(255),
    website character varying(255)
);


ALTER TABLE public.projects OWNER TO postgres;

--
-- Name: projects_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.projects_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.projects_id_seq OWNER TO postgres;

--
-- Name: projects_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.projects_id_seq OWNED BY public.projects.id;


--
-- Name: services; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.services (
    id integer NOT NULL,
    picture character varying(255),
    alt_fr character varying(255),
    alt_en character varying(255),
    title_fr character varying(255),
    title_en character varying(255),
    description_fr text,
    description_en text
);


ALTER TABLE public.services OWNER TO postgres;

--
-- Name: services_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.services_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.services_id_seq OWNER TO postgres;

--
-- Name: services_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.services_id_seq OWNED BY public.services.id;


--
-- Name: skills; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.skills (
    id integer NOT NULL,
    title character varying(100),
    logo character varying(255)
);


ALTER TABLE public.skills OWNER TO postgres;

--
-- Name: skills_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.skills_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.skills_id_seq OWNER TO postgres;

--
-- Name: skills_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.skills_id_seq OWNED BY public.skills.id;


--
-- Name: about id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.about ALTER COLUMN id SET DEFAULT nextval('public.about_id_seq'::regclass);


--
-- Name: admin id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.admin ALTER COLUMN id SET DEFAULT nextval('public.admin_id_seq'::regclass);


--
-- Name: formation id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.formation ALTER COLUMN id SET DEFAULT nextval('public.formation_id_seq'::regclass);


--
-- Name: navbar id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.navbar ALTER COLUMN id SET DEFAULT nextval('public.navbar_id_seq'::regclass);


--
-- Name: projects id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.projects ALTER COLUMN id SET DEFAULT nextval('public.projects_id_seq'::regclass);


--
-- Name: services id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.services ALTER COLUMN id SET DEFAULT nextval('public.services_id_seq'::regclass);


--
-- Name: skills id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.skills ALTER COLUMN id SET DEFAULT nextval('public.skills_id_seq'::regclass);


--
-- Data for Name: about; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.about (id, description_fr, description_en, opening_fr, opening_en) FROM stdin;
1	Après 11 ans en affaires réglementaires, où j'ai acquis de la rigueur et une expérience en gestion de projets, je me suis reconvertie dans le développement web via la formation Intégrateur Web OpenClassRooms. J'ai réalisé de nombreux projets en HTML, CSS, JavaScript, Sass, PHP et React, dont le site d'un autoentrepreneur, et plusieurs applications personnelles mettant en pratique l'accessibilité, le responsive design et les bonnes pratiques front-end.	After 12 years in regulatory affairs, where I gained rigor and project management experience, I transitioned into web development through the OpenClassRooms Front-End Integration program. I have completed numerous projects in HTML, CSS, JavaScript, Sass, PHP, and React, including a professional website for a freelancer, as well as several personal applications applying accessibility, responsive design, and front-end best practices.	Mon approche combine rigueur et créativité : je m'assure que chaque projet soit performant, maintenable et agréable à utiliser pour chaque utilisateur. Je cherche aujourd'hui à rejoindre une équipe front-end dynamique pour créer des solutions web innovantes tout en continuant à développer mes compétences techniques et UX.	My approach combines rigor and creativity: I make sure every project is high-performing, maintainable, and enjoyable for every user. I am now looking to join a dynamic front-end team to build innovative web solutions while continuing to strengthen my technical and UX skills.
\.


--
-- Data for Name: admin; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.admin (id, username, password_hash) FROM stdin;
4	admin	$2a$06$xq8GW01qPbefYkhQO4p2rurYWMoSNS3w/D7JlTmOaVwuBz8iTJxWa
\.


--
-- Data for Name: formation; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.formation (id, year, title_fr, title_en, description_fr, description_en) FROM stdin;
1	2025	Formation Intégrateur web Openclassrooms	OpenClassrooms Web Integrator Training	Certification professionnelle Développeur Informatique RNCP de niveau 5 (bac +2). Réalisation de 12 projets professionnalisants. Maîtrise de HTML, CSS, SASS, JavaScript, React & Redux, les appels API, Visual Studio Code, le responsive design, Git & GitHub.	Professional certification in Computer Development (RNCP Level 5, equivalent to a 2-year post-secondary degree). Completed 12 professional projects. Proficient in HTML, CSS, SASS, JavaScript, React & Redux, API calls, Visual Studio Code, responsive design, Git & GitHub.
2	2024	Reconversion développeur web	Transition to Web Development	Autoformation pendant 1 an, création d'un site web pour un auto-entrepreneur, utilisation de html/css, javascript et php.	Self-taught over 1 year, created a website for a freelance client using HTML/CSS, JavaScript and PHP.
3	↕	Gestion de projets en entreprise	Project Management in a Company	11 années d'expérience en entreprise en tant que chargée d'affaires réglementaires, travail en équipe, gestion des changements, gestion des spécifications avec les clients, gestion de projets.	11 years of professional experience as a Regulatory Affairs Manager: teamwork, change management, client specifications, project management.
4	2012	Formation ingénieur biomédical, ISIFC, Besançon	Biomedical Engineering Training, ISIFC, Besançon	Obtention du diplôme d'ingénieur après 3 ans de formation. Apprentissage des langages de programmation (C++ et Java), html et CSS, développement d'un puissance 4 et d'un programme pour un stimulateur musculaire.	Earning of an engineering degree after 3 years of study. Learning of programming languages (C++ and Java), HTML and CSS, and developing of a Connect Four game and a program for a muscle stimulator.
\.


--
-- Data for Name: navbar; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.navbar (id, page, link, title_fr, title_en) FROM stdin;
1	Accueil	about	À propos	About
2	Accueil	skills	Compétences	Skills
3	Accueil	projects	Projets	Projects
4	Accueil	formation	Formation	Education
5	Services	services	Services	Services
6	Services	contact	Contact	Contact
\.


--
-- Data for Name: projects; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.projects (id, title_fr, title_en, image, description_fr, description_en, tags_fr, tags_en, github, website) FROM stdin;
1	ArgentBank - Application bancaire	ArgentBank - Banking App	/assets/Image/ArgentBank.webp	Argent Bank est une nouvelle banque en ligne qui veut mettre en place un nouveau système d'authentification des utilisateurs grâce à une application web React et à l'implémentation de Redux pour le state management. Création de l'application web complète et responsive avec React.	Argent Bank is a new online bank aiming to implement a new user authentication system via a React web application and Redux for state management. Complete and responsive web application created with React.	{React,React-Router,Redux,CSS,Swagger}	{React,React-Router,Redux,CSS,Swagger}	https://github.com/JoelleTP/OCR_Projet10_ArgentBank-Frontend	\N
2	Kasa	Kasa	/assets/Image/Kasa.webp	Création d'une application web de location immobilière avec React et React Router en suivant les maquettes Figma.	Creation of a real estate rental web application using React and React Router following Figma designs.	{React,React-Router,SASS}	{React,React-Router,SASS}	https://github.com/JoelleTP/OCR_Projet7_Kasa	https://ocr-projet7-kasa-1t5hbrer7-joelle-thomas-pfliegers-projects.vercel.app
3	Digi-Plume	Digi-Plume	/assets/Image/Digi-plume.webp	Création d'un site interne responsive avec un formulaire de contact pour un auto-entrepreneur écrivain public.	Creation of a responsive internal website with a contact form for a freelance public writer.	{HTML,CSS,JavaScript,PHP}	{HTML,CSS,JavaScript,PHP}	\N	https://digi-plume.fr
4	Portfolio Sophie-Bluel	Sophie-Bluel Portfolio	/assets/Image/sophie-bluel.webp	Création du site portfolio d'une architecte d'intérieur : page de présentation des travaux, page de connexion de l'administrateur du site, modale permettant d'ajouter ou de supprimer de nouveaux travaux.	Creation of an interior architect's portfolio website: work showcase page, admin login page, modal for adding or deleting new projects.	{JavaScript,"Appel API",Node.js}	{JavaScript,"API Calls",Node.js}	https://github.com/JoelleTP/OCR_Projet6_sophie-bluel	\N
5	Ohmyfood	Ohmyfood	/assets/Image/ohmyfood.webp	Création d'un site “mobile first” qui répertorie 4 menus de restaurants gastronomiques disponible à partir d'une page d'accueil. Mise en place des animations du site.	Creation of a mobile-first website listing 4 gourmet restaurant menus accessible from a homepage. Implementation of site animations.	{HTML,SASS}	{HTML,SASS}	https://github.com/JoelleTP/OCR_Project4_ohmyfood	https://joelletp.github.io/OCR_Project4_ohmyfood/
6	724events	724events	/assets/Image/724events.webp	Débuggage et finalisation du site d'une agence événementiel, rédaction d'un cahier de recette et réalisation de tests unitaires et fonctionnels.	Debugging and finalization of an event agency's website, writing a test plan, and performing unit and functional testing.	{React,Jest,Yarn,Node.js}	{React,Jest,Yarn,Node.js}	https://github.com/JoelleTP/OCR_Projet9_724events	https://724events-git-main-joelle-thomas-pfliegers-projects.vercel.app
7	Qwenta	Qwenta	/assets/Image/Qwenta_notion.webp	Planification du développement du site Menu Maker de Qwenta, site permettant aux restaurateurs d'afficher et de mettre en page leurs menus facilement, en quelques clics. Mise en place des spécifications techniques, de la veille technologique et du tableau Kanban.	Planning the development of Qwenta's Menu Maker site, allowing restaurant owners to display and format their menus easily in a few clicks. Implementation of technical specifications, tech watch, and Kanban board.	{Notion,"Gestion de projets / Agile","Veille technologique"}	{Notion,"Project Management / Agile","Tech Watch"}	\N	\N
8	Booki	Booki	/assets/Image/Booki.webp	Création de la page d'accueil d'une agence de voyage avec HTML et CSS.	Creation of a travel agency homepage using HTML and CSS.	{HTML,CSS,Figma}	{HTML,CSS,Figma}		
9	Nina Carducci	Nina Carducci	/assets/Image/NinaCarducci.webp	Ce projet concerne le portfolio en ligne de Nina Carducci, une photographe basée à Bordeaux. Le site initial a été amélioré pour assurer une meilleure accessibilité, des performances optimisées et un bon référencement SEO.	This project concerns Nina Carducci's online portfolio, a photographer based in Bordeaux. The initial site was improved to ensure better accessibility, optimized performance, and good SEO.	{SEO,Accessibilité,HTML,CSS}	{SEO,Accessibility,HTML,CSS}	https://github.com/JoelleTP/OCR_Projet8_ninacarducci	https://joelletp.github.io/OCR_Projet8_ninacarducci
\.


--
-- Data for Name: services; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.services (id, picture, alt_fr, alt_en, title_fr, title_en, description_fr, description_en) FROM stdin;
1	/assets/Image/Creation.webp	symbole de créativité	creativity symbol	Création de site web	Website Creation	Création de site web de A à Z et discussion avec le client pour la mise en place du design	Creation of a website from start to finish, including discussions with the client to implement the design
2	/assets/Image/SEO.webp	symbole de SEO	SEO symbol	Accessibilité / SEO / Eco-conception	Accessibility / SEO / Eco-design	Amélioration accessibilité du site web existant pour les personnes handicapées ou amélioration de la visibilité du site sur le réseau	Improvement of an existing website’s accessibility for people with disabilities or enhancement of the visibility of the site online
3	/assets/Image/Debogage.webp	symbole de réparation	repair symbol	Débogage de site web	Website Debugging	Revue / reprise de site web existant pour réparer les bugs	Review / overhaul of an existing website to fix bugs
\.


--
-- Data for Name: skills; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.skills (id, title, logo) FROM stdin;
1	Javascript	/assets/Icone/Javascript.webp
2	CSS	/assets/Icone/CSS.webp
4	Github	/assets/Icone/Github.webp
5	Redux	/assets/Icone/Redux.webp
6	HTML	/assets/Icone/HTML.webp
7	SASS	/assets/Icone/Sass.webp
8	Vue.JS	/assets/Icone/VueJS.webp
9	Agile	/assets/Icone/Agile.webp
\.


--
-- Name: about_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.about_id_seq', 1, true);


--
-- Name: admin_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.admin_id_seq', 4, true);


--
-- Name: formation_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.formation_id_seq', 7, true);


--
-- Name: navbar_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.navbar_id_seq', 8, true);


--
-- Name: projects_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.projects_id_seq', 12, true);


--
-- Name: services_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.services_id_seq', 5, true);


--
-- Name: skills_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.skills_id_seq', 11, true);


--
-- Name: about about_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.about
    ADD CONSTRAINT about_pkey PRIMARY KEY (id);


--
-- Name: admin admin_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.admin
    ADD CONSTRAINT admin_pkey PRIMARY KEY (id);


--
-- Name: admin admin_username_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.admin
    ADD CONSTRAINT admin_username_key UNIQUE (username);


--
-- Name: formation formation_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.formation
    ADD CONSTRAINT formation_pkey PRIMARY KEY (id);


--
-- Name: navbar navbar_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.navbar
    ADD CONSTRAINT navbar_pkey PRIMARY KEY (id);


--
-- Name: projects projects_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.projects
    ADD CONSTRAINT projects_pkey PRIMARY KEY (id);


--
-- Name: services services_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.services
    ADD CONSTRAINT services_pkey PRIMARY KEY (id);


--
-- Name: skills skills_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.skills
    ADD CONSTRAINT skills_pkey PRIMARY KEY (id);


--
-- PostgreSQL database dump complete
--

\unrestrict a5LedBToir8qFC80s2IN3bgxTk4ylmWXuI7osnAfUFNaVp6XnPSsAPfUunWUmVd

