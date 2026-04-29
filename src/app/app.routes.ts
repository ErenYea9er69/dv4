import { Routes } from '@angular/router';
import { AIWrappers } from './ai-wrappers/ai-wrappers';
import { AddAIWrapper } from './add-ai-wrapper/add-ai-wrapper';
import { UpdateAIWrapper } from './update-ai-wrapper/update-ai-wrapper';
import { RechercheParState } from './recherche-par-state/recherche-par-state';
import { RechercheParNom } from './recherche-par-nom/recherche-par-nom';
import { Forbidden } from './forbidden/forbidden';
import { canActivateAuthRole } from './guards/auth-role.guard';
import { ListeOpenStates } from './liste-openstates/liste-openstates';
import { UserProfile } from './user-profile/user-profile';

export const routes: Routes = [
    {path: "aiWrappers", component: AIWrappers, canActivate: [canActivateAuthRole], data: { role: 'ADMIN' }},
    {path: "add-ai-wrapper", component: AddAIWrapper, canActivate: [canActivateAuthRole], data: { role: 'ADMIN' }},
    {path: "updateAIWrapper/:id", component: UpdateAIWrapper, canActivate: [canActivateAuthRole], data: { role: 'ADMIN' }},
    {path: "rechercheParTheme", component: RechercheParState},
    {path: "rechercheParNom", component: RechercheParNom},
    {path: "liste-themes", component: ListeOpenStates, canActivate: [canActivateAuthRole], data: { role: 'ADMIN' }},
    {path: 'profile', component: UserProfile},
    {path: 'forbidden', component: Forbidden},

    {path: "", redirectTo: "aiWrappers", pathMatch: "full"}
];